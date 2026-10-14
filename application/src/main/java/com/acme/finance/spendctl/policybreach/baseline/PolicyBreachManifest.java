package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.text.Text;

/** One policy breach manifest, with what the planners need to act on it. */
public final class PolicyBreachManifest {
    private final String code;
    private String label;
    private String ownerId;
    private final String currency;
    private int batchSize;
    private final int tenorDays;
    private final boolean visible;
    private final String country;
    private PolicyBreachManifestStatus status;

    public PolicyBreachManifest(
            String code,
            String label,
            String ownerId,
            String currency,
            int batchSize,
            int tenorDays,
            boolean visible,
            String country,
            PolicyBreachManifestStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.currency = currency;
        this.batchSize = batchSize;
        this.tenorDays = tenorDays;
        this.visible = visible;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCurrency() {
        return currency;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCountry() {
        return country;
    }

    public PolicyBreachManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachManifestStatus status) {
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

    public boolean canMoveTo(PolicyBreachManifestStatus next) {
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
                return next == PolicyBreachManifestStatus.PUBLISHED;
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

    public void moveTo(PolicyBreachManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) batchSize + (double) tenorDays) * 100.0) / 100.0;
    }

    public PolicyBreachManifest copy() {
        return new PolicyBreachManifest(code, label, ownerId, currency, batchSize, tenorDays, visible, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
