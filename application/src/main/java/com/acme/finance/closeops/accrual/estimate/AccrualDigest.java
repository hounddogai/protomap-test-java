package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;

/** A accrual digest. Its code is unique within a tenant. */
public final class AccrualDigest {
    private String code;
    private String name;
    private final String category;
    private final String unit;
    private final String country;
    private final String checksum;
    private final double ceiling;
    private AccrualDigestStatus status;

    public AccrualDigest(
            String code,
            String name,
            String category,
            String unit,
            String country,
            String checksum,
            double ceiling,
            AccrualDigestStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.unit = unit;
        this.country = country;
        this.checksum = checksum;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public String getUnit() {
        return unit;
    }

    public String getCountry() {
        return country;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public AccrualDigestStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualDigestStatus status) {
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

    public boolean canMoveTo(AccrualDigestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AccrualDigestStatus.FAILED;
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

    public void moveTo(AccrualDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return ceiling;
    }

    public AccrualDigest copy() {
        return new AccrualDigest(code, name, category, unit, country, checksum, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
