package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.text.Text;

/** A journal forecast as the journal team keeps it. */
public final class JournalForecast {
    private final String code;
    private final String name;
    private String region;
    private final boolean active;
    private int version;
    private int batchSize;
    private JournalForecastStatus status;

    public JournalForecast(
            String code,
            String name,
            String region,
            boolean active,
            int version,
            int batchSize,
            JournalForecastStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.active = active;
        this.version = version;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isActive() {
        return active;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public JournalForecastStatus getStatus() {
        return status;
    }

    public void setStatus(JournalForecastStatus status) {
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

    public boolean canMoveTo(JournalForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == JournalForecastStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == JournalForecastStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(JournalForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netExposure() {
        return Math.round((double) batchSize * (double) version * 100.0) / 100.0;
    }

    public JournalForecast copy() {
        return new JournalForecast(code, name, region, active, version, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
