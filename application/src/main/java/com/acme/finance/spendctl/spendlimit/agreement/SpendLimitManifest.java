package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;

/** A spend limit manifest. Its code is unique within a tenant. */
public final class SpendLimitManifest {
    private final String code;
    private final String label;
    private final int retries;
    private final double margin;
    private String country;
    private double ceiling;
    private SpendLimitManifestStatus status;

    public SpendLimitManifest(
            String code,
            String label,
            int retries,
            double margin,
            String country,
            double ceiling,
            SpendLimitManifestStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.margin = margin;
        this.country = country;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public double getMargin() {
        return margin;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public SpendLimitManifestStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitManifestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SpendLimitManifestStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == SpendLimitManifestStatus.DRAINING;
            }
            case DRAINING -> {
                return next == SpendLimitManifestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "spend limit manifest", code);
    }

    public double weightedVolume() {
        return Math.round((double) retries * margin * 100.0) / 100.0;
    }

    public SpendLimitManifest copy() {
        return new SpendLimitManifest(code, label, retries, margin, country, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
