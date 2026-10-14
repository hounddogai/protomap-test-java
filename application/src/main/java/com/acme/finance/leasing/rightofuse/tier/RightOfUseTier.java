package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A right of use tier as the right of use team keeps it. */
public final class RightOfUseTier {
    private final String code;
    private String name;
    private String entityCode;
    private String locale;
    private final double principal;
    private final int attempts;
    private int version;
    private final String segment;
    private final List<String> tags;
    private final int limit;
    private final double exposure;
    private RightOfUseTierStatus status;

    public RightOfUseTier(
            String code,
            String name,
            String entityCode,
            String locale,
            double principal,
            int attempts,
            int version,
            String segment,
            List<String> tags,
            int limit,
            double exposure,
            RightOfUseTierStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.locale = locale;
        this.principal = principal;
        this.attempts = attempts;
        this.version = version;
        this.segment = segment;
        this.tags = tags;
        this.limit = limit;
        this.exposure = exposure;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSegment() {
        return segment;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getLimit() {
        return limit;
    }

    public double getExposure() {
        return exposure;
    }

    public RightOfUseTierStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RightOfUseTierStatus.REVOKED;
            }
            case GRANTED -> {
                return next == RightOfUseTierStatus.REVOKED || next == RightOfUseTierStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "right of use tier", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round((double) attempts * exposure * 100.0) / 100.0;
    }

    public RightOfUseTier copy() {
        return new RightOfUseTier(
                code,
                name,
                entityCode,
                locale,
                principal,
                attempts,
                version,
                segment,
                tags,
                limit,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
