package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.text.Text;

/** The record of a submission rollup and its current status. */
public final class SubmissionRollup {
    private final String code;
    private String title;
    private double rate;
    private double approvalLimit;
    private String entityCode;
    private final int graceDays;
    private String label;
    private final double floorValue;
    private final String phone;
    private final String channel;
    private SubmissionRollupStatus status;

    public SubmissionRollup(
            String code,
            String title,
            double rate,
            double approvalLimit,
            String entityCode,
            int graceDays,
            String label,
            double floorValue,
            String phone,
            String channel,
            SubmissionRollupStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.approvalLimit = approvalLimit;
        this.entityCode = entityCode;
        this.graceDays = graceDays;
        this.label = label;
        this.floorValue = floorValue;
        this.phone = phone;
        this.channel = channel;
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

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getPhone() {
        return phone;
    }

    public String getChannel() {
        return channel;
    }

    public SubmissionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionRollupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "submission rollup", code);
    }

    public double weightedLoad() {
        return Math.round(((double) graceDays + rate) * 100.0) / 100.0;
    }

    public SubmissionRollup copy() {
        return new SubmissionRollup(
                code,
                title,
                rate,
                approvalLimit,
                entityCode,
                graceDays,
                label,
                floorValue,
                phone,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
