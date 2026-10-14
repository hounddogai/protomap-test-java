package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;

/** A filing draft as the filing team keeps it. */
public final class FilingDraft {
    private final String code;
    private final String title;
    private final String region;
    private final double approvalLimit;
    private final double ceiling;
    private final String channel;
    private int expiresAt;
    private final int batchSize;
    private final int valueDate;
    private final double ratio;
    private FilingDraftStatus status;

    public FilingDraft(
            String code,
            String title,
            String region,
            double approvalLimit,
            double ceiling,
            String channel,
            int expiresAt,
            int batchSize,
            int valueDate,
            double ratio,
            FilingDraftStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.approvalLimit = approvalLimit;
        this.ceiling = ceiling;
        this.channel = channel;
        this.expiresAt = expiresAt;
        this.batchSize = batchSize;
        this.valueDate = valueDate;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getChannel() {
        return channel;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getRatio() {
        return ratio;
    }

    public FilingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FilingDraftStatus status) {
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

    public boolean canMoveTo(FilingDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FilingDraftStatus.COMPLETED || next == FilingDraftStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == FilingDraftStatus.COMPLETED || next == FilingDraftStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == FilingDraftStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == FilingDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((approvalLimit + ratio) * 100.0) / 100.0;
    }

    public FilingDraft copy() {
        return new FilingDraft(
                code,
                title,
                region,
                approvalLimit,
                ceiling,
                channel,
                expiresAt,
                batchSize,
                valueDate,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
