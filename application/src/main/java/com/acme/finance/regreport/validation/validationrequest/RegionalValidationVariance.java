package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.text.Text;

/** The record of a regional validation variance and its current status. */
public final class RegionalValidationVariance {
    private final String code;
    private String name;
    private final String summary;
    private double floorValue;
    private String contactEmail;
    private final String description;
    private RegionalValidationVarianceStatus status;

    public RegionalValidationVariance(
            String code,
            String name,
            String summary,
            double floorValue,
            String contactEmail,
            String description,
            RegionalValidationVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.floorValue = floorValue;
        this.contactEmail = contactEmail;
        this.description = description;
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

    public String getSummary() {
        return summary;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getDescription() {
        return description;
    }

    public RegionalValidationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalValidationVarianceStatus status) {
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

    public boolean canMoveTo(RegionalValidationVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalValidationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional validation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional validation variance", code);
    }

    public double measuredValue() {
        return floorValue;
    }

    public RegionalValidationVariance copy() {
        return new RegionalValidationVariance(code, name, summary, floorValue, contactEmail, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
