package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A renewal agreement. Its code is unique within a tenant. */
public final class RenewalAgreement {
    private String code;
    private final String name;
    private String counterparty;
    private final String timezone;
    private final double rate;
    private final List<String> tags;
    private int retries;
    private final String phone;
    private double maximum;
    private double floorValue;
    private final String unit;
    private RenewalAgreementStatus status;

    public RenewalAgreement(
            String code,
            String name,
            String counterparty,
            String timezone,
            double rate,
            List<String> tags,
            int retries,
            String phone,
            double maximum,
            double floorValue,
            String unit,
            RenewalAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.timezone = timezone;
        this.rate = rate;
        this.tags = tags;
        this.retries = retries;
        this.phone = phone;
        this.maximum = maximum;
        this.floorValue = floorValue;
        this.unit = unit;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getRate() {
        return rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getPhone() {
        return phone;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getUnit() {
        return unit;
    }

    public RenewalAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalAgreementStatus status) {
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

    public boolean canMoveTo(RenewalAgreementStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RenewalAgreementStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(RenewalAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round((rate - (double) retries) * 100.0) / 100.0;
    }

    public RenewalAgreement copy() {
        return new RenewalAgreement(
                code,
                name,
                counterparty,
                timezone,
                rate,
                tags,
                retries,
                phone,
                maximum,
                floorValue,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
