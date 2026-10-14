package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;

public final class DefaultStatutoryReturnSegments {
    private DefaultStatutoryReturnSegments() {}

    /** Starts a default statutory return segment in status proposed. */
    public static DefaultStatutoryReturnSegment newDefaultStatutoryReturnSegment(String code, String title) {
        return new DefaultStatutoryReturnSegment(
                code,
                title,
                "",
                "",
                "",
                0.0,
                false,
                new ArrayList<>(),
                false,
                0.0,
                DefaultStatutoryReturnSegmentStatus.PROPOSED);
    }
}
