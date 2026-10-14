package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.text.Text;

/** A exposure entry as the exposure team keeps it. */
public final class ExposureEntry {
    private final String code;
    private final String name;
    private final String contactEmail;
    private final String entityCode;
    private final String checksum;
    private final int retries;
    private final double interestRate;
    private final int limit;
    private final int quantity;
    private final String glAccount;
    private final String unit;
    private ExposureEntryStatus status;

    public ExposureEntry(
            String code,
            String name,
            String contactEmail,
            String entityCode,
            String checksum,
            int retries,
            double interestRate,
            int limit,
            int quantity,
            String glAccount,
            String unit,
            ExposureEntryStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.entityCode = entityCode;
        this.checksum = checksum;
        this.retries = retries;
        this.interestRate = interestRate;
        this.limit = limit;
        this.quantity = quantity;
        this.glAccount = glAccount;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getRetries() {
        return retries;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getLimit() {
        return limit;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getUnit() {
        return unit;
    }

    public ExposureEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureEntryStatus status) {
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

    public boolean canMoveTo(ExposureEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ExposureEntryStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ExposureEntryStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round((double) quantity * (double) retries * 100.0) / 100.0;
    }

    public ExposureEntry copy() {
        return new ExposureEntry(
                code,
                name,
                contactEmail,
                entityCode,
                checksum,
                retries,
                interestRate,
                limit,
                quantity,
                glAccount,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
