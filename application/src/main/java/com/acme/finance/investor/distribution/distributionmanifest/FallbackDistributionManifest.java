package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One fallback distribution manifest, with what the planners need to act on it. */
public final class FallbackDistributionManifest {
    private final String code;
    private String name;
    private String ledgerCode;
    private final int attempts;
    private final double cost;
    private final Map<String, String> attributes;
    private String externalRef;
    private FallbackDistributionManifestStatus status;

    public FallbackDistributionManifest(
            String code,
            String name,
            String ledgerCode,
            int attempts,
            double cost,
            Map<String, String> attributes,
            String externalRef,
            FallbackDistributionManifestStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.attempts = attempts;
        this.cost = cost;
        this.attributes = attributes;
        this.externalRef = externalRef;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getCost() {
        return cost;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public FallbackDistributionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDistributionManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackDistributionManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackDistributionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback distribution manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double netExposure() {
        return Math.round(((double) attempts + cost) * 100.0) / 100.0;
    }

    public FallbackDistributionManifest copy() {
        return new FallbackDistributionManifest(
                code,
                name,
                ledgerCode,
                attempts,
                cost,
                attributes,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
