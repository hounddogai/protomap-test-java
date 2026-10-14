package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A statutory return digest. Its code is unique within a tenant. */
public final class StatutoryReturnDigest {
    private final String code;
    private String label;
    private final int sequence;
    private String externalRef;
    private int attempts;
    private final String country;
    private int endsAt;
    private final double floorValue;
    private final List<String> tags;
    private final String region;
    private StatutoryReturnDigestStatus status;

    public StatutoryReturnDigest(
            String code,
            String label,
            int sequence,
            String externalRef,
            int attempts,
            String country,
            int endsAt,
            double floorValue,
            List<String> tags,
            String region,
            StatutoryReturnDigestStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.externalRef = externalRef;
        this.attempts = attempts;
        this.country = country;
        this.endsAt = endsAt;
        this.floorValue = floorValue;
        this.tags = tags;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getSequence() {
        return sequence;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getCountry() {
        return country;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getRegion() {
        return region;
    }

    public StatutoryReturnDigestStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnDigestStatus status) {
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

    public boolean canMoveTo(StatutoryReturnDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == StatutoryReturnDigestStatus.REVOKED || next == StatutoryReturnDigestStatus.EXPIRED;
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

    public void moveTo(StatutoryReturnDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedVolume() {
        return Math.round(floorValue * (double) attempts * 100.0) / 100.0;
    }

    public StatutoryReturnDigest copy() {
        return new StatutoryReturnDigest(
                code,
                label,
                sequence,
                externalRef,
                attempts,
                country,
                endsAt,
                floorValue,
                tags,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
