package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.text.Text;

/** A lenient elimination audit. Its code is unique within a tenant. */
public final class LenientEliminationAudit {
    private String code;
    private String name;
    private final boolean visible;
    private final String phone;
    private int revision;
    private double taxRate;
    private final double principal;
    private final int capacity;
    private final int valueDate;
    private LenientEliminationAuditStatus status;

    public LenientEliminationAudit(
            String code,
            String name,
            boolean visible,
            String phone,
            int revision,
            double taxRate,
            double principal,
            int capacity,
            int valueDate,
            LenientEliminationAuditStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.phone = phone;
        this.revision = revision;
        this.taxRate = taxRate;
        this.principal = principal;
        this.capacity = capacity;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getPhone() {
        return phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LenientEliminationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(LenientEliminationAuditStatus status) {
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

    public boolean canMoveTo(LenientEliminationAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LenientEliminationAuditStatus.REJECTED || next == LenientEliminationAuditStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == LenientEliminationAuditStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientEliminationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient elimination audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "lenient elimination audit", code);
    }

    public double projectedValue() {
        return Math.round((principal + taxRate) * 100.0) / 100.0;
    }

    public LenientEliminationAudit copy() {
        return new LenientEliminationAudit(
                code,
                name,
                visible,
                phone,
                revision,
                taxRate,
                principal,
                capacity,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
