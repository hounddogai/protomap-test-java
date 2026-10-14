package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.text.Text;

/** A spend limit batch. Its code is unique within a tenant. */
public final class SpendLimitBatch {
    private final String code;
    private String title;
    private String channel;
    private final double ratio;
    private double approvalLimit;
    private final int tenorDays;
    private int version;
    private String name;
    private SpendLimitBatchStatus status;

    public SpendLimitBatch(
            String code,
            String title,
            String channel,
            double ratio,
            double approvalLimit,
            int tenorDays,
            int version,
            String name,
            SpendLimitBatchStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.ratio = ratio;
        this.approvalLimit = approvalLimit;
        this.tenorDays = tenorDays;
        this.version = version;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getRatio() {
        return ratio;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SpendLimitBatchStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitBatchStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == SpendLimitBatchStatus.RESOLVED || next == SpendLimitBatchStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == SpendLimitBatchStatus.REOPENED || next == SpendLimitBatchStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == SpendLimitBatchStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "spend limit batch", code);
    }

    public double weightedLoad() {
        return Math.round(approvalLimit * (double) tenorDays * 100.0) / 100.0;
    }

    public SpendLimitBatch copy() {
        return new SpendLimitBatch(code, title, channel, ratio, approvalLimit, tenorDays, version, name, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
