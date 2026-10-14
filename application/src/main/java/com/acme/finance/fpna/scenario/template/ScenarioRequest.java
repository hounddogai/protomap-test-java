package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A scenario request as the scenario team keeps it. */
public final class ScenarioRequest {
    private final String code;
    private final String title;
    private final Map<String, String> attributes;
    private final String currency;
    private final int bookingDate;
    private final String country;
    private final String entityCode;
    private final String channel;
    private final double score;
    private final String ownerId;
    private ScenarioRequestStatus status;

    public ScenarioRequest(
            String code,
            String title,
            Map<String, String> attributes,
            String currency,
            int bookingDate,
            String country,
            String entityCode,
            String channel,
            double score,
            String ownerId,
            ScenarioRequestStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.currency = currency;
        this.bookingDate = bookingDate;
        this.country = country;
        this.entityCode = entityCode;
        this.channel = channel;
        this.score = score;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCurrency() {
        return currency;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCountry() {
        return country;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getChannel() {
        return channel;
    }

    public double getScore() {
        return score;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ScenarioRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioRequestStatus status) {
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

    public boolean canMoveTo(ScenarioRequestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScenarioRequestStatus.DRAINING;
            }
            case WARMING -> {
                return next == ScenarioRequestStatus.DRAINING || next == ScenarioRequestStatus.STOPPED;
            }
            case READY -> {
                return next == ScenarioRequestStatus.DRAINING || next == ScenarioRequestStatus.STOPPED;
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

    public void moveTo(ScenarioRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double weightedValue() {
        return Math.round((score + (double) bookingDate) * 100.0) / 100.0;
    }

    public ScenarioRequest copy() {
        return new ScenarioRequest(
                code,
                title,
                attributes,
                currency,
                bookingDate,
                country,
                entityCode,
                channel,
                score,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
