package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.text.Text;

/** A credit line adjustment as the credit line team keeps it. */
public final class CreditLineAdjustment {
    private String code;
    private final String title;
    private final String country;
    private String description;
    private final String ledgerCode;
    private final int batchSize;
    private final boolean pinned;
    private final String notes;
    private CreditLineAdjustmentStatus status;

    public CreditLineAdjustment(
            String code,
            String title,
            String country,
            String description,
            String ledgerCode,
            int batchSize,
            boolean pinned,
            String notes,
            CreditLineAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.description = description;
        this.ledgerCode = ledgerCode;
        this.batchSize = batchSize;
        this.pinned = pinned;
        this.notes = notes;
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

    public String getCountry() {
        return country;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getNotes() {
        return notes;
    }

    public CreditLineAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineAdjustmentStatus status) {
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

    public boolean canMoveTo(CreditLineAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CreditLineAdjustmentStatus.REJECTED || next == CreditLineAdjustmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == CreditLineAdjustmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CreditLineAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "credit line adjustment", code);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public CreditLineAdjustment copy() {
        return new CreditLineAdjustment(
                code,
                title,
                country,
                description,
                ledgerCode,
                batchSize,
                pinned,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
