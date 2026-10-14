package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A collateral tier as the collateral team keeps it. */
public final class CollateralTier {
    private String code;
    private final String label;
    private int updatedAt;
    private int version;
    private String region;
    private final double budget;
    private final Map<String, String> attributes;
    private String title;
    private final String timezone;
    private final String costCenter;
    private final String locale;
    private CollateralTierStatus status;

    public CollateralTier(
            String code,
            String label,
            int updatedAt,
            int version,
            String region,
            double budget,
            Map<String, String> attributes,
            String title,
            String timezone,
            String costCenter,
            String locale,
            CollateralTierStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.version = version;
        this.region = region;
        this.budget = budget;
        this.attributes = attributes;
        this.title = title;
        this.timezone = timezone;
        this.costCenter = costCenter;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getBudget() {
        return budget;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLocale() {
        return locale;
    }

    public CollateralTierStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralTierStatus status) {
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

    public boolean canMoveTo(CollateralTierStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == CollateralTierStatus.COMPLETED || next == CollateralTierStatus.CANCELLED;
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

    public void moveTo(CollateralTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "collateral tier", code);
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

    public double adjustedVolume() {
        return Math.round((double) updatedAt * (double) version * 100.0) / 100.0;
    }

    public CollateralTier copy() {
        return new CollateralTier(
                code,
                label,
                updatedAt,
                version,
                region,
                budget,
                attributes,
                title,
                timezone,
                costCenter,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
