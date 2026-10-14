package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;

/** A rolling nexus preference. Its code is unique within a tenant. */
public final class RollingNexusPreference {
    private final String code;
    private String label;
    private int windowDays;
    private final int quantity;
    private final int retries;
    private final double cost;
    private int startsAt;
    private final int expiresAt;
    private String ledgerCode;
    private final String entityCode;
    private final String description;
    private RollingNexusPreferenceStatus status;

    public RollingNexusPreference(
            String code,
            String label,
            int windowDays,
            int quantity,
            int retries,
            double cost,
            int startsAt,
            int expiresAt,
            String ledgerCode,
            String entityCode,
            String description,
            RollingNexusPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.quantity = quantity;
        this.retries = retries;
        this.cost = cost;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.ledgerCode = ledgerCode;
        this.entityCode = entityCode;
        this.description = description;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getRetries() {
        return retries;
    }

    public double getCost() {
        return cost;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getDescription() {
        return description;
    }

    public RollingNexusPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RollingNexusPreferenceStatus status) {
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

    public boolean canMoveTo(RollingNexusPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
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
                return next == RollingNexusPreferenceStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingNexusPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling nexus preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling nexus preference", code);
    }

    public double projectedVolume() {
        return Math.round((cost - (double) windowDays) * 100.0) / 100.0;
    }

    public RollingNexusPreference copy() {
        return new RollingNexusPreference(
                code,
                label,
                windowDays,
                quantity,
                retries,
                cost,
                startsAt,
                expiresAt,
                ledgerCode,
                entityCode,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
