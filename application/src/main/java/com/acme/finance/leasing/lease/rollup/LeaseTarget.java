package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.text.Text;

/** A lease target. Its code is unique within a tenant. */
public final class LeaseTarget {
    private String code;
    private final String label;
    private final String checksum;
    private final double discount;
    private double principal;
    private final boolean visible;
    private LeaseTargetStatus status;

    public LeaseTarget(
            String code,
            String label,
            String checksum,
            double discount,
            double principal,
            boolean visible,
            LeaseTargetStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.discount = discount;
        this.principal = principal;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public boolean isVisible() {
        return visible;
    }

    public LeaseTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseTargetStatus status) {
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

    public boolean canMoveTo(LeaseTargetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LeaseTargetStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == LeaseTargetStatus.PUBLISHED || next == LeaseTargetStatus.RETIRED;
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

    public void moveTo(LeaseTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lease target", code);
    }

    public double effectiveExposure() {
        return Math.round((principal + discount) * 100.0) / 100.0;
    }

    public LeaseTarget copy() {
        return new LeaseTarget(code, label, checksum, discount, principal, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
