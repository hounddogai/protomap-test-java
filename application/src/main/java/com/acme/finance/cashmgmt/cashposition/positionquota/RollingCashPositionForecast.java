package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a rolling cash position forecast and its current status. */
public final class RollingCashPositionForecast {
    private final String code;
    private final String title;
    private int createdAt;
    private final double weight;
    private final double fxRate;
    private final String segment;
    private final Map<String, String> attributes;
    private final String ledgerCode;
    private RollingCashPositionForecastStatus status;

    public RollingCashPositionForecast(
            String code,
            String title,
            int createdAt,
            double weight,
            double fxRate,
            String segment,
            Map<String, String> attributes,
            String ledgerCode,
            RollingCashPositionForecastStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.weight = weight;
        this.fxRate = fxRate;
        this.segment = segment;
        this.attributes = attributes;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getWeight() {
        return weight;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSegment() {
        return segment;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public RollingCashPositionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCashPositionForecastStatus status) {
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

    public boolean canMoveTo(RollingCashPositionForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingCashPositionForecastStatus.GRANTED || next == RollingCashPositionForecastStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RollingCashPositionForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingCashPositionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling cash position forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double effectiveLoad() {
        return Math.round((fxRate + (double) createdAt) * 100.0) / 100.0;
    }

    public RollingCashPositionForecast copy() {
        return new RollingCashPositionForecast(
                code,
                title,
                createdAt,
                weight,
                fxRate,
                segment,
                attributes,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
