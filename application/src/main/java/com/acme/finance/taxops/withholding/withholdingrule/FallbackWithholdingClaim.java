package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A fallback withholding claim. Its code is unique within a tenant. */
public final class FallbackWithholdingClaim {
    private final String code;
    private final String name;
    private final String segment;
    private final int retries;
    private final List<String> tags;
    private final double exposure;
    private final String ledgerCode;
    private final boolean visible;
    private final String label;
    private FallbackWithholdingClaimStatus status;

    public FallbackWithholdingClaim(
            String code,
            String name,
            String segment,
            int retries,
            List<String> tags,
            double exposure,
            String ledgerCode,
            boolean visible,
            String label,
            FallbackWithholdingClaimStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.retries = retries;
        this.tags = tags;
        this.exposure = exposure;
        this.ledgerCode = ledgerCode;
        this.visible = visible;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public int getRetries() {
        return retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getExposure() {
        return exposure;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLabel() {
        return label;
    }

    public FallbackWithholdingClaimStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackWithholdingClaimStatus status) {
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

    public boolean canMoveTo(FallbackWithholdingClaimStatus next) {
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
                return next == FallbackWithholdingClaimStatus.REVOKED;
            }
            case REVOKED -> {
                return next == FallbackWithholdingClaimStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackWithholdingClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback withholding claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback withholding claim", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedVolume() {
        return Math.round((double) retries * exposure * 100.0) / 100.0;
    }

    public FallbackWithholdingClaim copy() {
        return new FallbackWithholdingClaim(
                code,
                name,
                segment,
                retries,
                tags,
                exposure,
                ledgerCode,
                visible,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
