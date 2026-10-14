package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.text.Text;

/** One pending collateral metric, with what the planners need to act on it. */
public final class PendingCollateralMetric {
    private final String code;
    private final String title;
    private int version;
    private int createdAt;
    private final String counterparty;
    private final String locale;
    private final double maximum;
    private PendingCollateralMetricStatus status;

    public PendingCollateralMetric(
            String code,
            String title,
            int version,
            int createdAt,
            String counterparty,
            String locale,
            double maximum,
            PendingCollateralMetricStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.createdAt = createdAt;
        this.counterparty = counterparty;
        this.locale = locale;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getLocale() {
        return locale;
    }

    public double getMaximum() {
        return maximum;
    }

    public PendingCollateralMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCollateralMetricStatus status) {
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

    public boolean canMoveTo(PendingCollateralMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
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
                return next == PendingCollateralMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingCollateralMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending collateral metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "pending collateral metric", code);
    }

    public double netLoad() {
        return Math.round((maximum - (double) createdAt) * 100.0) / 100.0;
    }

    public PendingCollateralMetric copy() {
        return new PendingCollateralMetric(code, title, version, createdAt, counterparty, locale, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
