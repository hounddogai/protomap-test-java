package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;

/** A allocation rollup. Its code is unique within a tenant. */
public final class AllocationRollup {
    private final String code;
    private String name;
    private String costCenter;
    private int createdAt;
    private double principal;
    private final double weight;
    private final int quantity;
    private final double margin;
    private String ledgerCode;
    private final String notes;
    private final String contactEmail;
    private AllocationRollupStatus status;

    public AllocationRollup(
            String code,
            String name,
            String costCenter,
            int createdAt,
            double principal,
            double weight,
            int quantity,
            double margin,
            String ledgerCode,
            String notes,
            String contactEmail,
            AllocationRollupStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.createdAt = createdAt;
        this.principal = principal;
        this.weight = weight;
        this.quantity = quantity;
        this.margin = margin;
        this.ledgerCode = ledgerCode;
        this.notes = notes;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getWeight() {
        return weight;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getMargin() {
        return margin;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getNotes() {
        return notes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public AllocationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationRollupStatus status) {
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

    public boolean canMoveTo(AllocationRollupStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AllocationRollupStatus.COMPLETED || next == AllocationRollupStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == AllocationRollupStatus.IN_PROGRESS || next == AllocationRollupStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == AllocationRollupStatus.COMPLETED || next == AllocationRollupStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AllocationRollupStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AllocationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedLoad() {
        return Math.round((margin + (double) createdAt) * 100.0) / 100.0;
    }

    public AllocationRollup copy() {
        return new AllocationRollup(
                code,
                name,
                costCenter,
                createdAt,
                principal,
                weight,
                quantity,
                margin,
                ledgerCode,
                notes,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
