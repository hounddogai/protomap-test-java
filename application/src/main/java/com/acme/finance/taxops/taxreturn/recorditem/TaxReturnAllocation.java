package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.text.Text;

/** A tax return allocation as the tax return team keeps it. */
public final class TaxReturnAllocation {
    private String code;
    private final String label;
    private final double interestRate;
    private final int batchSize;
    private final int durationMinutes;
    private String checksum;
    private int version;
    private TaxReturnAllocationStatus status;

    public TaxReturnAllocation(
            String code,
            String label,
            double interestRate,
            int batchSize,
            int durationMinutes,
            String checksum,
            int version,
            TaxReturnAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.batchSize = batchSize;
        this.durationMinutes = durationMinutes;
        this.checksum = checksum;
        this.version = version;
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

    public double getInterestRate() {
        return interestRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public TaxReturnAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnAllocationStatus status) {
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

    public boolean canMoveTo(TaxReturnAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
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
                return next == TaxReturnAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((double) batchSize * interestRate * 100.0) / 100.0;
    }

    public TaxReturnAllocation copy() {
        return new TaxReturnAllocation(
                code,
                label,
                interestRate,
                batchSize,
                durationMinutes,
                checksum,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
