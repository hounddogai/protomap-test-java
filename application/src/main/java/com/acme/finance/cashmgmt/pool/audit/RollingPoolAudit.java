package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.text.Text;

/** The record of a rolling pool audit and its current status. */
public final class RollingPoolAudit {
    private final String code;
    private final String label;
    private final double discount;
    private final String fiscalPeriod;
    private final String category;
    private final int sequence;
    private int version;
    private RollingPoolAuditStatus status;

    public RollingPoolAudit(
            String code,
            String label,
            double discount,
            String fiscalPeriod,
            String category,
            int sequence,
            int version,
            RollingPoolAuditStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.fiscalPeriod = fiscalPeriod;
        this.category = category;
        this.sequence = sequence;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCategory() {
        return category;
    }

    public int getSequence() {
        return sequence;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public RollingPoolAuditStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPoolAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingPoolAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingPoolAuditStatus.APPROVED;
            }
            case APPROVED -> {
                return next == RollingPoolAuditStatus.REJECTED;
            }
            case REJECTED -> {
                return next == RollingPoolAuditStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingPoolAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling pool audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedExposure() {
        return Math.round((discount + (double) version) * 100.0) / 100.0;
    }

    public RollingPoolAudit copy() {
        return new RollingPoolAudit(code, label, discount, fiscalPeriod, category, sequence, version, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
