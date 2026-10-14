package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.text.Text;

/** A driver request. Its code is unique within a tenant. */
public final class DriverRequest {
    private final String code;
    private String label;
    private final double approvalLimit;
    private String fiscalPeriod;
    private String counterparty;
    private final double interestRate;
    private int createdAt;
    private final int graceDays;
    private final double threshold;
    private final String country;
    private DriverRequestStatus status;

    public DriverRequest(
            String code,
            String label,
            double approvalLimit,
            String fiscalPeriod,
            String counterparty,
            double interestRate,
            int createdAt,
            int graceDays,
            double threshold,
            String country,
            DriverRequestStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.fiscalPeriod = fiscalPeriod;
        this.counterparty = counterparty;
        this.interestRate = interestRate;
        this.createdAt = createdAt;
        this.graceDays = graceDays;
        this.threshold = threshold;
        this.country = country;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCountry() {
        return country;
    }

    public DriverRequestStatus getStatus() {
        return status;
    }

    public void setStatus(DriverRequestStatus status) {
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

    public boolean canMoveTo(DriverRequestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((double) graceDays * interestRate * 100.0) / 100.0;
    }

    public DriverRequest copy() {
        return new DriverRequest(
                code,
                label,
                approvalLimit,
                fiscalPeriod,
                counterparty,
                interestRate,
                createdAt,
                graceDays,
                threshold,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
