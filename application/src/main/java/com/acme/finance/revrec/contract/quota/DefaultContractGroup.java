package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.text.Text;

/** The record of a default contract group and its current status. */
public final class DefaultContractGroup {
    private final String code;
    private final String label;
    private final String summary;
    private final String externalRef;
    private int endsAt;
    private final double ratio;
    private final String checksum;
    private final boolean approved;
    private DefaultContractGroupStatus status;

    public DefaultContractGroup(
            String code,
            String label,
            String summary,
            String externalRef,
            int endsAt,
            double ratio,
            String checksum,
            boolean approved,
            DefaultContractGroupStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.externalRef = externalRef;
        this.endsAt = endsAt;
        this.ratio = ratio;
        this.checksum = checksum;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isApproved() {
        return approved;
    }

    public DefaultContractGroupStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultContractGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultContractGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultContractGroupStatus.ACTIVE || next == DefaultContractGroupStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == DefaultContractGroupStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == DefaultContractGroupStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == DefaultContractGroupStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultContractGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default contract group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) endsAt - ratio) * 100.0) / 100.0;
    }

    public DefaultContractGroup copy() {
        return new DefaultContractGroup(code, label, summary, externalRef, endsAt, ratio, checksum, approved, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
