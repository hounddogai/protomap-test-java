package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** The record of a nav review and its current status. */
public final class NavReview {
    private final String code;
    private String name;
    private double floorValue;
    private final List<String> tags;
    private int attempts;
    private final Map<String, String> attributes;
    private final String counterparty;
    private final String contactEmail;
    private double fxRate;
    private NavReviewStatus status;

    public NavReview(
            String code,
            String name,
            double floorValue,
            List<String> tags,
            int attempts,
            Map<String, String> attributes,
            String counterparty,
            String contactEmail,
            double fxRate,
            NavReviewStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.tags = tags;
        this.attempts = attempts;
        this.attributes = attributes;
        this.counterparty = counterparty;
        this.contactEmail = contactEmail;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public NavReviewStatus getStatus() {
        return status;
    }

    public void setStatus(NavReviewStatus status) {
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

    public boolean canMoveTo(NavReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == NavReviewStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == NavReviewStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(NavReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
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

    public double netValue() {
        return Math.round(((double) attempts + fxRate) * 100.0) / 100.0;
    }

    public NavReview copy() {
        return new NavReview(
                code,
                name,
                floorValue,
                tags,
                attempts,
                attributes,
                counterparty,
                contactEmail,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
