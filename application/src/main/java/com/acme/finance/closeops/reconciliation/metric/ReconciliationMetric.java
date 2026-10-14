package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;

/** One reconciliation metric, with what the planners need to act on it. */
public final class ReconciliationMetric {
    private String code;
    private String label;
    private double principal;
    private final int limit;
    private final double floorValue;
    private int revision;
    private int expiresAt;
    private String locale;
    private ReconciliationMetricStatus status;

    public ReconciliationMetric(
            String code,
            String label,
            double principal,
            int limit,
            double floorValue,
            int revision,
            int expiresAt,
            String locale,
            ReconciliationMetricStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.limit = limit;
        this.floorValue = floorValue;
        this.revision = revision;
        this.expiresAt = expiresAt;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getLimit() {
        return limit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public ReconciliationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationMetricStatus status) {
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

    public boolean canMoveTo(ReconciliationMetricStatus next) {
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
                    case REVOKED, EXPIRED -> {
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

    public void moveTo(ReconciliationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "reconciliation metric", code);
    }

    public double projectedTotal() {
        return Math.round(floorValue * (double) expiresAt * 100.0) / 100.0;
    }

    public ReconciliationMetric copy() {
        return new ReconciliationMetric(code, label, principal, limit, floorValue, revision, expiresAt, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
