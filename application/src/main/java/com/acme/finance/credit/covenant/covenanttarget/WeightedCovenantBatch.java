package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.text.Text;

/** The record of a weighted covenant batch and its current status. */
public final class WeightedCovenantBatch {
    private final String code;
    private final String name;
    private final String entityCode;
    private final double margin;
    private final String country;
    private final String region;
    private final boolean archived;
    private final double amount;
    private final int attempts;
    private final double weight;
    private final String glAccount;
    private WeightedCovenantBatchStatus status;

    public WeightedCovenantBatch(
            String code,
            String name,
            String entityCode,
            double margin,
            String country,
            String region,
            boolean archived,
            double amount,
            int attempts,
            double weight,
            String glAccount,
            WeightedCovenantBatchStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.margin = margin;
        this.country = country;
        this.region = region;
        this.archived = archived;
        this.amount = amount;
        this.attempts = attempts;
        this.weight = weight;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMargin() {
        return margin;
    }

    public String getCountry() {
        return country;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getAmount() {
        return amount;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getWeight() {
        return weight;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public WeightedCovenantBatchStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCovenantBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedCovenantBatchStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedCovenantBatchStatus.FAILED;
            }
            case QUEUED -> {
                return next == WeightedCovenantBatchStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedCovenantBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted covenant batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(weight * amount * 100.0) / 100.0;
    }

    public WeightedCovenantBatch copy() {
        return new WeightedCovenantBatch(
                code,
                name,
                entityCode,
                margin,
                country,
                region,
                archived,
                amount,
                attempts,
                weight,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
