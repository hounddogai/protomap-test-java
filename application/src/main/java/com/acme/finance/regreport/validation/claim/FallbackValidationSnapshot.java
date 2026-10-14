package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.text.Text;

/** A fallback validation snapshot as the validation team keeps it. */
public final class FallbackValidationSnapshot {
    private String code;
    private final String title;
    private int batchSize;
    private final int quantity;
    private double amount;
    private final String ledgerCode;
    private int valueDate;
    private String costCenter;
    private FallbackValidationSnapshotStatus status;

    public FallbackValidationSnapshot(
            String code,
            String title,
            int batchSize,
            int quantity,
            double amount,
            String ledgerCode,
            int valueDate,
            String costCenter,
            FallbackValidationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.quantity = quantity;
        this.amount = amount;
        this.ledgerCode = ledgerCode;
        this.valueDate = valueDate;
        this.costCenter = costCenter;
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

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public FallbackValidationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackValidationSnapshotStatus status) {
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

    public boolean canMoveTo(FallbackValidationSnapshotStatus next) {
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
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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
                return next == FallbackValidationSnapshotStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackValidationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback validation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedTotal() {
        return Math.round(((double) batchSize + (double) valueDate) * 100.0) / 100.0;
    }

    public FallbackValidationSnapshot copy() {
        return new FallbackValidationSnapshot(
                code,
                title,
                batchSize,
                quantity,
                amount,
                ledgerCode,
                valueDate,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
