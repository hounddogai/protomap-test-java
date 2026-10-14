package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.text.Text;

/** A default credit line budget. Its code is unique within a tenant. */
public final class DefaultCreditLineBudget {
    private final String code;
    private String name;
    private final double exposure;
    private int version;
    private final String summary;
    private final int batchSize;
    private double amount;
    private int createdAt;
    private final int sequence;
    private final String locale;
    private final String country;
    private DefaultCreditLineBudgetStatus status;

    public DefaultCreditLineBudget(
            String code,
            String name,
            double exposure,
            int version,
            String summary,
            int batchSize,
            double amount,
            int createdAt,
            int sequence,
            String locale,
            String country,
            DefaultCreditLineBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.version = version;
        this.summary = summary;
        this.batchSize = batchSize;
        this.amount = amount;
        this.createdAt = createdAt;
        this.sequence = sequence;
        this.locale = locale;
        this.country = country;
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

    public double getExposure() {
        return exposure;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSummary() {
        return summary;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getSequence() {
        return sequence;
    }

    public String getLocale() {
        return locale;
    }

    public String getCountry() {
        return country;
    }

    public DefaultCreditLineBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCreditLineBudgetStatus status) {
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

    public boolean canMoveTo(DefaultCreditLineBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == DefaultCreditLineBudgetStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == DefaultCreditLineBudgetStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultCreditLineBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default credit line budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(amount * (double) batchSize * 100.0) / 100.0;
    }

    public DefaultCreditLineBudget copy() {
        return new DefaultCreditLineBudget(
                code,
                name,
                exposure,
                version,
                summary,
                batchSize,
                amount,
                createdAt,
                sequence,
                locale,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
