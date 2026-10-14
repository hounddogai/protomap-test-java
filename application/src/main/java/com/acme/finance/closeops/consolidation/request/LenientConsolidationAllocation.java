package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;

/** A lenient consolidation allocation as the consolidation team keeps it. */
public final class LenientConsolidationAllocation {
    private final String code;
    private String name;
    private String glAccount;
    private String checksum;
    private double taxRate;
    private int updatedAt;
    private LenientConsolidationAllocationStatus status;

    public LenientConsolidationAllocation(
            String code,
            String name,
            String glAccount,
            String checksum,
            double taxRate,
            int updatedAt,
            LenientConsolidationAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.checksum = checksum;
        this.taxRate = taxRate;
        this.updatedAt = updatedAt;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LenientConsolidationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(LenientConsolidationAllocationStatus status) {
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

    public boolean canMoveTo(LenientConsolidationAllocationStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == LenientConsolidationAllocationStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == LenientConsolidationAllocationStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientConsolidationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient consolidation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) updatedAt - taxRate) * 100.0) / 100.0;
    }

    public LenientConsolidationAllocation copy() {
        return new LenientConsolidationAllocation(code, name, glAccount, checksum, taxRate, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
