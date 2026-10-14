package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;

/** A forecast manifest. Its code is unique within a tenant. */
public final class ForecastManifest {
    private final String code;
    private String name;
    private String contactEmail;
    private final String category;
    private final String checksum;
    private double amount;
    private ForecastManifestStatus status;

    public ForecastManifest(
            String code,
            String name,
            String contactEmail,
            String category,
            String checksum,
            double amount,
            ForecastManifestStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.category = category;
        this.checksum = checksum;
        this.amount = amount;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCategory() {
        return category;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public ForecastManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastManifestStatus status) {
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

    public boolean canMoveTo(ForecastManifestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ForecastManifestStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ForecastManifestStatus.REOPENED || next == ForecastManifestStatus.ARCHIVED;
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

    public void moveTo(ForecastManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "forecast manifest", code);
    }

    public double measuredValue() {
        return amount;
    }

    public ForecastManifest copy() {
        return new ForecastManifest(code, name, contactEmail, category, checksum, amount, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
