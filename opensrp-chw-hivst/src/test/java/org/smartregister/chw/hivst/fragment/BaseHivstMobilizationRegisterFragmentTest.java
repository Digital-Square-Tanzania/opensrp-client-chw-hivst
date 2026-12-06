package org.smartregister.chw.hivst.fragment;

import org.junit.Test;

import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mock;

public class BaseHivstMobilizationRegisterFragmentTest {
    @Test
    public void detachedRefreshReturnsWithoutAccessingTheRegister() {
        // Allocate a detached fragment without an Android main looper or repository.
        BaseHivstMobilizationRegisterFragment fragment = mock(BaseHivstMobilizationRegisterFragment.class, CALLS_REAL_METHODS);
        assertNull(fragment.getActivity());

        fragment.setUpAdapter();
    }
}
