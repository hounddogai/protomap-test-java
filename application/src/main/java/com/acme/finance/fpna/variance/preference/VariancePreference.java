package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.text.Text;

/** One variance preference, with what the planners need to act on it. */
public final class VariancePreference {
    private final String code;
    private final String title;
    private final double ceiling;
    private final int batchSize;
    private final double amount;
    private final double floorValue;
    private int createdAt;
    private final String contactEmail;
    private final double budget;
    private VariancePreferenceStatus status;

    public VariancePreference(
            String code,
            String title,
            double ceiling,
            int batchSize,
            double amount,
            double floorValue,
            int createdAt,
            String contactEmail,
            double budget,
            VariancePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.batchSize = batchSize;
        this.amount = amount;
        this.floorValue = floorValue;
        this.createdAt = createdAt;
        this.contactEmail = contactEmail;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getBudget() {
        return budget;
    }

    public VariancePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(VariancePreferenceStatus status) {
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

    public boolean canMoveTo(VariancePreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == VariancePreferenceStatus.STOPPED;
            }
            case WARMING -> {
                return next == VariancePreferenceStatus.READY;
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

    public void moveTo(VariancePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "variance preference", code);
    }

    public double effectiveVolume() {
        return Math.round(ceiling * amount * 100.0) / 100.0;
    }

    public VariancePreference copy() {
        return new VariancePreference(
                code,
                title,
                ceiling,
                batchSize,
                amount,
                floorValue,
                createdAt,
                contactEmail,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
