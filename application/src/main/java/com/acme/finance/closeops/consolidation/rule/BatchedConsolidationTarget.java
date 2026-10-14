package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;

/** A batched consolidation target. Its code is unique within a tenant. */
public final class BatchedConsolidationTarget {
    private String code;
    private String title;
    private int expiresAt;
    private int graceDays;
    private double taxRate;
    private final double discount;
    private BatchedConsolidationTargetStatus status;

    public BatchedConsolidationTarget(
            String code,
            String title,
            int expiresAt,
            int graceDays,
            double taxRate,
            double discount,
            BatchedConsolidationTargetStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.discount = discount;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public BatchedConsolidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedConsolidationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedConsolidationTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == BatchedConsolidationTargetStatus.REVOKED;
            }
            case REVOKED -> {
                return next == BatchedConsolidationTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedConsolidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched consolidation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched consolidation target", code);
    }

    public double effectiveLoad() {
        return Math.round((taxRate + (double) graceDays) * 100.0) / 100.0;
    }

    public BatchedConsolidationTarget copy() {
        return new BatchedConsolidationTarget(code, title, expiresAt, graceDays, taxRate, discount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
