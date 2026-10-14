package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.text.Text;

/** A global consolidation draft as the consolidation team keeps it. */
public final class GlobalConsolidationDraft {
    private String code;
    private final String title;
    private final boolean archived;
    private final double floorValue;
    private final boolean pinned;
    private String segment;
    private final double approvalLimit;
    private final double threshold;
    private GlobalConsolidationDraftStatus status;

    public GlobalConsolidationDraft(
            String code,
            String title,
            boolean archived,
            double floorValue,
            boolean pinned,
            String segment,
            double approvalLimit,
            double threshold,
            GlobalConsolidationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.floorValue = floorValue;
        this.pinned = pinned;
        this.segment = segment;
        this.approvalLimit = approvalLimit;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getThreshold() {
        return threshold;
    }

    public GlobalConsolidationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalConsolidationDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalConsolidationDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalConsolidationDraftStatus.IN_PROGRESS || next == GlobalConsolidationDraftStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == GlobalConsolidationDraftStatus.IN_PROGRESS || next == GlobalConsolidationDraftStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == GlobalConsolidationDraftStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalConsolidationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global consolidation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netTotal() {
        return Math.round((approvalLimit - floorValue) * 100.0) / 100.0;
    }

    public GlobalConsolidationDraft copy() {
        return new GlobalConsolidationDraft(
                code,
                title,
                archived,
                floorValue,
                pinned,
                segment,
                approvalLimit,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
