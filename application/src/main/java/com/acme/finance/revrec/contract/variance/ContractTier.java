package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.text.Text;

/** A contract tier. Its code is unique within a tenant. */
public final class ContractTier {
    private String code;
    private final String label;
    private final boolean approved;
    private int valueDate;
    private double weight;
    private int startsAt;
    private ContractTierStatus status;

    public ContractTier(
            String code,
            String label,
            boolean approved,
            int valueDate,
            double weight,
            int startsAt,
            ContractTierStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.valueDate = valueDate;
        this.weight = weight;
        this.startsAt = startsAt;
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

    public boolean isApproved() {
        return approved;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ContractTierStatus getStatus() {
        return status;
    }

    public void setStatus(ContractTierStatus status) {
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

    public boolean canMoveTo(ContractTierStatus next) {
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
                return next == ContractTierStatus.PUBLISHED;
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

    public void moveTo(ContractTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "contract tier", code);
    }

    public double netTotal() {
        return Math.round(((double) valueDate - weight) * 100.0) / 100.0;
    }

    public ContractTier copy() {
        return new ContractTier(code, label, approved, valueDate, weight, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
