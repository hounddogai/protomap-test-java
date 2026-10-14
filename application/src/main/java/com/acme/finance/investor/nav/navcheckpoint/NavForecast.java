package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A nav forecast as the nav team keeps it. */
public final class NavForecast {
    private String code;
    private final String label;
    private int windowDays;
    private final String glAccount;
    private final Map<String, String> attributes;
    private int revision;
    private String currency;
    private final int version;
    private final String description;
    private int batchSize;
    private NavForecastStatus status;

    public NavForecast(
            String code,
            String label,
            int windowDays,
            String glAccount,
            Map<String, String> attributes,
            int revision,
            String currency,
            int version,
            String description,
            int batchSize,
            NavForecastStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.glAccount = glAccount;
        this.attributes = attributes;
        this.revision = revision;
        this.currency = currency;
        this.version = version;
        this.description = description;
        this.batchSize = batchSize;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getVersion() {
        return version;
    }

    public String getDescription() {
        return description;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public NavForecastStatus getStatus() {
        return status;
    }

    public void setStatus(NavForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == NavForecastStatus.COMPLETED || next == NavForecastStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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
        return Math.round(((double) batchSize - (double) windowDays) * 100.0) / 100.0;
    }

    public NavForecast copy() {
        return new NavForecast(
                code,
                label,
                windowDays,
                glAccount,
                attributes,
                revision,
                currency,
                version,
                description,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
