package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.text.Text;

/** One validation digest, with what the planners need to act on it. */
public final class ValidationDigest {
    private final String code;
    private String name;
    private int revision;
    private int retries;
    private final double cost;
    private String country;
    private String costCenter;
    private final String source;
    private final String label;
    private int startsAt;
    private ValidationDigestStatus status;

    public ValidationDigest(
            String code,
            String name,
            int revision,
            int retries,
            double cost,
            String country,
            String costCenter,
            String source,
            String label,
            int startsAt,
            ValidationDigestStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.retries = retries;
        this.cost = cost;
        this.country = country;
        this.costCenter = costCenter;
        this.source = source;
        this.label = label;
        this.startsAt = startsAt;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getCost() {
        return cost;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ValidationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ValidationDigestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ValidationDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "validation digest", code);
    }

    public double projectedVolume() {
        return Math.round(((double) startsAt - (double) retries) * 100.0) / 100.0;
    }

    public ValidationDigest copy() {
        return new ValidationDigest(
                code,
                name,
                revision,
                retries,
                cost,
                country,
                costCenter,
                source,
                label,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
