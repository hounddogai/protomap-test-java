package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.text.Text;

/** One receipt mapping, with what the planners need to act on it. */
public final class ReceiptMapping {
    private String code;
    private String label;
    private final double discount;
    private final boolean active;
    private final int batchSize;
    private final boolean visible;
    private final double floorValue;
    private final boolean pinned;
    private String glAccount;
    private String counterparty;
    private final double interestRate;
    private ReceiptMappingStatus status;

    public ReceiptMapping(
            String code,
            String label,
            double discount,
            boolean active,
            int batchSize,
            boolean visible,
            double floorValue,
            boolean pinned,
            String glAccount,
            String counterparty,
            double interestRate,
            ReceiptMappingStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.active = active;
        this.batchSize = batchSize;
        this.visible = visible;
        this.floorValue = floorValue;
        this.pinned = pinned;
        this.glAccount = glAccount;
        this.counterparty = counterparty;
        this.interestRate = interestRate;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isActive() {
        return active;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ReceiptMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptMappingStatus status) {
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

    public boolean canMoveTo(ReceiptMappingStatus next) {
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
                    case RETIRED -> {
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

    public void moveTo(ReceiptMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "receipt mapping", code);
    }

    public double projectedValue() {
        return Math.round(interestRate * discount * 100.0) / 100.0;
    }

    public ReceiptMapping copy() {
        return new ReceiptMapping(
                code,
                label,
                discount,
                active,
                batchSize,
                visible,
                floorValue,
                pinned,
                glAccount,
                counterparty,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
