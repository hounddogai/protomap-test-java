package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;

/** A covenant ledger as the covenant team keeps it. */
public final class CovenantLedger {
    private final String code;
    private String name;
    private String externalRef;
    private final String locale;
    private double minimum;
    private final String country;
    private final int batchSize;
    private int valueDate;
    private double approvalLimit;
    private final double interestRate;
    private CovenantLedgerStatus status;

    public CovenantLedger(
            String code,
            String name,
            String externalRef,
            String locale,
            double minimum,
            String country,
            int batchSize,
            int valueDate,
            double approvalLimit,
            double interestRate,
            CovenantLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.locale = locale;
        this.minimum = minimum;
        this.country = country;
        this.batchSize = batchSize;
        this.valueDate = valueDate;
        this.approvalLimit = approvalLimit;
        this.interestRate = interestRate;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getLocale() {
        return locale;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getCountry() {
        return country;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CovenantLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CovenantLedgerStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == CovenantLedgerStatus.DRAINING || next == CovenantLedgerStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CovenantLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CovenantLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "covenant ledger", code);
    }

    public double weightedTotal() {
        return Math.round((minimum - approvalLimit) * 100.0) / 100.0;
    }

    public CovenantLedger copy() {
        return new CovenantLedger(
                code,
                name,
                externalRef,
                locale,
                minimum,
                country,
                batchSize,
                valueDate,
                approvalLimit,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
