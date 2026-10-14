package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.text.Text;

/** A capped approval chain summary as the approval chain team keeps it. */
public final class CappedApprovalChainSummary {
    private String code;
    private String title;
    private final int durationMinutes;
    private final boolean archived;
    private int sequence;
    private CappedApprovalChainSummaryStatus status;

    public CappedApprovalChainSummary(
            String code,
            String title,
            int durationMinutes,
            boolean archived,
            int sequence,
            CappedApprovalChainSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.sequence = sequence;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public CappedApprovalChainSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CappedApprovalChainSummaryStatus status) {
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

    public boolean canMoveTo(CappedApprovalChainSummaryStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CappedApprovalChainSummaryStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CappedApprovalChainSummaryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CappedApprovalChainSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped approval chain summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netTotal() {
        return Math.round((double) sequence * (double) durationMinutes * 100.0) / 100.0;
    }

    public CappedApprovalChainSummary copy() {
        return new CappedApprovalChainSummary(code, title, durationMinutes, archived, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
