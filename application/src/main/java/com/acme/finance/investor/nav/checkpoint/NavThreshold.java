package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A nav threshold. Its code is unique within a tenant. */
public final class NavThreshold {
    private final String code;
    private final String title;
    private final int graceDays;
    private final Map<String, String> attributes;
    private final String fiscalPeriod;
    private final int attempts;
    private final String country;
    private final int quantity;
    private final double fxRate;
    private final double approvalLimit;
    private NavThresholdStatus status;

    public NavThreshold(
            String code,
            String title,
            int graceDays,
            Map<String, String> attributes,
            String fiscalPeriod,
            int attempts,
            String country,
            int quantity,
            double fxRate,
            double approvalLimit,
            NavThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.attributes = attributes;
        this.fiscalPeriod = fiscalPeriod;
        this.attempts = attempts;
        this.country = country;
        this.quantity = quantity;
        this.fxRate = fxRate;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCountry() {
        return country;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public NavThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(NavThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == NavThresholdStatus.SUSPENDED || next == NavThresholdStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == NavThresholdStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedVolume() {
        return Math.round((double) attempts * fxRate * 100.0) / 100.0;
    }

    public NavThreshold copy() {
        return new NavThreshold(
                code,
                title,
                graceDays,
                attributes,
                fiscalPeriod,
                attempts,
                country,
                quantity,
                fxRate,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
