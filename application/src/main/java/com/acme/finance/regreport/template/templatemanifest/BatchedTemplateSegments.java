package com.acme.finance.regreport.template.templatemanifest;

public final class BatchedTemplateSegments {
    private BatchedTemplateSegments() {}

    /** Starts a batched template segment in status proposed. */
    public static BatchedTemplateSegment newBatchedTemplateSegment(String code, String name) {
        return new BatchedTemplateSegment(
                code,
                name,
                "",
                0,
                "",
                0,
                "",
                "",
                0,
                0.0,
                BatchedTemplateSegmentStatus.PROPOSED);
    }
}
