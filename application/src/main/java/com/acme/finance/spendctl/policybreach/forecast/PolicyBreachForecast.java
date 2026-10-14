package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A policy breach forecast. Its code is unique within a tenant. */
public final class PolicyBreachForecast {
    private final String code;
    private final String name;
    private final double discount;
    private final String ownerId;
    private final List<String> tags;
    private final String unit;
    private final String glAccount;
    private final boolean pinned;
    private final String label;
    private int expiresAt;
    private final int updatedAt;
    private PolicyBreachForecastStatus status;

    public PolicyBreachForecast(
            String code,
            String name,
            double discount,
            String ownerId,
            List<String> tags,
            String unit,
            String glAccount,
            boolean pinned,
            String label,
            int expiresAt,
            int updatedAt,
            PolicyBreachForecastStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.ownerId = ownerId;
        this.tags = tags;
        this.unit = unit;
        this.glAccount = glAccount;
        this.pinned = pinned;
        this.label = label;
        this.expiresAt = expiresAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getUnit() {
        return unit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public PolicyBreachForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachForecastStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "policy breach forecast", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round((double) expiresAt * discount * 100.0) / 100.0;
    }

    public PolicyBreachForecast copy() {
        return new PolicyBreachForecast(
                code,
                name,
                discount,
                ownerId,
                tags,
                unit,
                glAccount,
                pinned,
                label,
                expiresAt,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
