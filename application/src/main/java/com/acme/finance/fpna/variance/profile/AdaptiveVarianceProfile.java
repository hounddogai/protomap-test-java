package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.text.Text;

/** One adaptive variance profile, with what the planners need to act on it. */
public final class AdaptiveVarianceProfile {
    private final String code;
    private final String name;
    private final String entityCode;
    private final String timezone;
    private final String contactEmail;
    private final double minimum;
    private final String counterparty;
    private AdaptiveVarianceProfileStatus status;

    public AdaptiveVarianceProfile(
            String code,
            String name,
            String entityCode,
            String timezone,
            String contactEmail,
            double minimum,
            String counterparty,
            AdaptiveVarianceProfileStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.timezone = timezone;
        this.contactEmail = contactEmail;
        this.minimum = minimum;
        this.counterparty = counterparty;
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

    public String getTimezone() {
        return timezone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public AdaptiveVarianceProfileStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveVarianceProfileStatus status) {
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

    public boolean canMoveTo(AdaptiveVarianceProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AdaptiveVarianceProfileStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == AdaptiveVarianceProfileStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveVarianceProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive variance profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return minimum;
    }

    public AdaptiveVarianceProfile copy() {
        return new AdaptiveVarianceProfile(
                code,
                name,
                entityCode,
                timezone,
                contactEmail,
                minimum,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
