package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A statutory return target as the statutory return team keeps it. */
public final class StatutoryReturnTarget {
    private String code;
    private String title;
    private int capacity;
    private String country;
    private final List<String> tags;
    private final double fxRate;
    private int expiresAt;
    private final boolean visible;
    private StatutoryReturnTargetStatus status;

    public StatutoryReturnTarget(
            String code,
            String title,
            int capacity,
            String country,
            List<String> tags,
            double fxRate,
            int expiresAt,
            boolean visible,
            StatutoryReturnTargetStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.country = country;
        this.tags = tags;
        this.fxRate = fxRate;
        this.expiresAt = expiresAt;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public StatutoryReturnTargetStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnTargetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == StatutoryReturnTargetStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedValue() {
        return Math.round((fxRate + (double) expiresAt) * 100.0) / 100.0;
    }

    public StatutoryReturnTarget copy() {
        return new StatutoryReturnTarget(code, title, capacity, country, tags, fxRate, expiresAt, visible, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
