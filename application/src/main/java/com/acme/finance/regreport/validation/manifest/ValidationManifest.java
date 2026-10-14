package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A validation manifest. Its code is unique within a tenant. */
public final class ValidationManifest {
    private final String code;
    private final String name;
    private final String country;
    private final double cost;
    private final int graceDays;
    private int expiresAt;
    private String category;
    private final List<String> tags;
    private ValidationManifestStatus status;

    public ValidationManifest(
            String code,
            String name,
            String country,
            double cost,
            int graceDays,
            int expiresAt,
            String category,
            List<String> tags,
            ValidationManifestStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.cost = cost;
        this.graceDays = graceDays;
        this.expiresAt = expiresAt;
        this.category = category;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public double getCost() {
        return cost;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<String> getTags() {
        return tags;
    }

    public ValidationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationManifestStatus status) {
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

    public boolean canMoveTo(ValidationManifestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ValidationManifestStatus.ARCHIVED;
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
                return next == ValidationManifestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ValidationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "validation manifest", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round((double) graceDays * cost * 100.0) / 100.0;
    }

    public ValidationManifest copy() {
        return new ValidationManifest(code, name, country, cost, graceDays, expiresAt, category, tags, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
