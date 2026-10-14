package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a pending submission budget and its current status. */
public final class PendingSubmissionBudget {
    private String code;
    private final String label;
    private String checksum;
    private String fiscalPeriod;
    private final Map<String, String> attributes;
    private final String timezone;
    private final double amount;
    private double interestRate;
    private int version;
    private PendingSubmissionBudgetStatus status;

    public PendingSubmissionBudget(
            String code,
            String label,
            String checksum,
            String fiscalPeriod,
            Map<String, String> attributes,
            String timezone,
            double amount,
            double interestRate,
            int version,
            PendingSubmissionBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.fiscalPeriod = fiscalPeriod;
        this.attributes = attributes;
        this.timezone = timezone;
        this.amount = amount;
        this.interestRate = interestRate;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getAmount() {
        return amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public PendingSubmissionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PendingSubmissionBudgetStatus status) {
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

    public boolean canMoveTo(PendingSubmissionBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingSubmissionBudgetStatus.VALIDATED || next == PendingSubmissionBudgetStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(PendingSubmissionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending submission budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedExposure() {
        return Math.round((interestRate - (double) version) * 100.0) / 100.0;
    }

    public PendingSubmissionBudget copy() {
        return new PendingSubmissionBudget(
                code,
                label,
                checksum,
                fiscalPeriod,
                attributes,
                timezone,
                amount,
                interestRate,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
