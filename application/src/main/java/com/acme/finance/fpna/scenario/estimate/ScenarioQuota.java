package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.text.Text;

/** One scenario quota, with what the planners need to act on it. */
public final class ScenarioQuota {
    private final String code;
    private final String name;
    private final int capacity;
    private int expiresAt;
    private final String country;
    private final double exposure;
    private final boolean visible;
    private final String summary;
    private final String channel;
    private final String contactEmail;
    private ScenarioQuotaStatus status;

    public ScenarioQuota(
            String code,
            String name,
            int capacity,
            int expiresAt,
            String country,
            double exposure,
            boolean visible,
            String summary,
            String channel,
            String contactEmail,
            ScenarioQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.expiresAt = expiresAt;
        this.country = country;
        this.exposure = exposure;
        this.visible = visible;
        this.summary = summary;
        this.channel = channel;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCountry() {
        return country;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSummary() {
        return summary;
    }

    public String getChannel() {
        return channel;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public ScenarioQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioQuotaStatus status) {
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

    public boolean canMoveTo(ScenarioQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScenarioQuotaStatus.WARMING || next == ScenarioQuotaStatus.READY;
            }
            case WARMING -> {
                return next == ScenarioQuotaStatus.DRAINING;
            }
            case READY -> {
                return next == ScenarioQuotaStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round(((double) capacity + exposure) * 100.0) / 100.0;
    }

    public ScenarioQuota copy() {
        return new ScenarioQuota(
                code,
                name,
                capacity,
                expiresAt,
                country,
                exposure,
                visible,
                summary,
                channel,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
