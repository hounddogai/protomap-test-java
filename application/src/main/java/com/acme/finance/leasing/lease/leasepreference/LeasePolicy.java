package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One lease policy, with what the planners need to act on it. */
public final class LeasePolicy {
    private String code;
    private String name;
    private final int tenorDays;
    private final String contactEmail;
    private double margin;
    private final String ownerId;
    private double discount;
    private final List<String> tags;
    private double rate;
    private final double fxRate;
    private final String timezone;
    private LeasePolicyStatus status;

    public LeasePolicy(
            String code,
            String name,
            int tenorDays,
            String contactEmail,
            double margin,
            String ownerId,
            double discount,
            List<String> tags,
            double rate,
            double fxRate,
            String timezone,
            LeasePolicyStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.contactEmail = contactEmail;
        this.margin = margin;
        this.ownerId = ownerId;
        this.discount = discount;
        this.tags = tags;
        this.rate = rate;
        this.fxRate = fxRate;
        this.timezone = timezone;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public LeasePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(LeasePolicyStatus status) {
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

    public boolean canMoveTo(LeasePolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LeasePolicyStatus.REVOKED;
            }
            case GRANTED -> {
                return next == LeasePolicyStatus.REVOKED || next == LeasePolicyStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LeasePolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LeasePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease policy", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round((double) tenorDays * margin * 100.0) / 100.0;
    }

    public LeasePolicy copy() {
        return new LeasePolicy(
                code,
                name,
                tenorDays,
                contactEmail,
                margin,
                ownerId,
                discount,
                tags,
                rate,
                fxRate,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
