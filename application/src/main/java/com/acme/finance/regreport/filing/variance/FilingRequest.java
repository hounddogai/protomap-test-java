package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.text.Text;

/** A filing request. Its code is unique within a tenant. */
public final class FilingRequest {
    private final String code;
    private final String label;
    private final double discount;
    private final int valueDate;
    private final String checksum;
    private final double taxRate;
    private final String costCenter;
    private FilingRequestStatus status;

    public FilingRequest(
            String code,
            String label,
            double discount,
            int valueDate,
            String checksum,
            double taxRate,
            String costCenter,
            FilingRequestStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.valueDate = valueDate;
        this.checksum = checksum;
        this.taxRate = taxRate;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public FilingRequestStatus getStatus() {
        return status;
    }

    public void setStatus(FilingRequestStatus status) {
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

    public boolean canMoveTo(FilingRequestStatus next) {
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == FilingRequestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FilingRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing request", code);
    }

    public double projectedLoad() {
        return Math.round((taxRate - discount) * 100.0) / 100.0;
    }

    public FilingRequest copy() {
        return new FilingRequest(code, label, discount, valueDate, checksum, taxRate, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
