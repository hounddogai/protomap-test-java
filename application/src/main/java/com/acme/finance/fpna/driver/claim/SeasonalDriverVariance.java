package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A seasonal driver variance. Its code is unique within a tenant. */
public final class SeasonalDriverVariance {
    private String code;
    private String title;
    private final Map<String, String> attributes;
    private int startsAt;
    private final int expiresAt;
    private String glAccount;
    private String region;
    private int version;
    private final double maximum;
    private SeasonalDriverVarianceStatus status;

    public SeasonalDriverVariance(
            String code,
            String title,
            Map<String, String> attributes,
            int startsAt,
            int expiresAt,
            String glAccount,
            String region,
            int version,
            double maximum,
            SeasonalDriverVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.glAccount = glAccount;
        this.region = region;
        this.version = version;
        this.maximum = maximum;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMaximum() {
        return maximum;
    }

    public SeasonalDriverVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalDriverVarianceStatus status) {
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

    public boolean canMoveTo(SeasonalDriverVarianceStatus next) {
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
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == SeasonalDriverVarianceStatus.COMPLETED || next == SeasonalDriverVarianceStatus.CANCELLED;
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

    public void moveTo(SeasonalDriverVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal driver variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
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

    public double effectiveLoad() {
        return Math.round(((double) startsAt + (double) version) * 100.0) / 100.0;
    }

    public SeasonalDriverVariance copy() {
        return new SeasonalDriverVariance(
                code,
                title,
                attributes,
                startsAt,
                expiresAt,
                glAccount,
                region,
                version,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
