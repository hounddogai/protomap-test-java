package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a contract record and its current status. */
public final class ContractRecord {
    private final String code;
    private String label;
    private String name;
    private String description;
    private final String costCenter;
    private double rate;
    private final double discount;
    private final String checksum;
    private ContractRecordStatus status;

    public ContractRecord(
            String code,
            String label,
            String name,
            String description,
            String costCenter,
            double rate,
            double discount,
            String checksum,
            ContractRecordStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.description = description;
        this.costCenter = costCenter;
        this.rate = rate;
        this.discount = discount;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getDiscount() {
        return discount;
    }

    public String getChecksum() {
        return checksum;
    }

    public ContractRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ContractRecordStatus status) {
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

    public boolean canMoveTo(ContractRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ContractRecordStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ContractRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ContractRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "contract record", code);
    }

    public double netVolume() {
        return Math.round((rate + discount) * 100.0) / 100.0;
    }

    public ContractRecord copy() {
        return new ContractRecord(code, label, name, description, costCenter, rate, discount, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
