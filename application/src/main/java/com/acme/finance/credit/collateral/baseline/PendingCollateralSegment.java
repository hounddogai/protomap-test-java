package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a pending collateral segment and its current status. */
public final class PendingCollateralSegment {
    private final String code;
    private final String name;
    private final String category;
    private final String ownerId;
    private final double principal;
    private final String source;
    private final String glAccount;
    private final List<String> tags;
    private int endsAt;
    private final int quantity;
    private PendingCollateralSegmentStatus status;

    public PendingCollateralSegment(
            String code,
            String name,
            String category,
            String ownerId,
            double principal,
            String source,
            String glAccount,
            List<String> tags,
            int endsAt,
            int quantity,
            PendingCollateralSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.ownerId = ownerId;
        this.principal = principal;
        this.source = source;
        this.glAccount = glAccount;
        this.tags = tags;
        this.endsAt = endsAt;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSource() {
        return source;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public PendingCollateralSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCollateralSegmentStatus status) {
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

    public boolean canMoveTo(PendingCollateralSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PendingCollateralSegmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingCollateralSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending collateral segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending collateral segment", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round((principal + (double) endsAt) * 100.0) / 100.0;
    }

    public PendingCollateralSegment copy() {
        return new PendingCollateralSegment(
                code,
                name,
                category,
                ownerId,
                principal,
                source,
                glAccount,
                tags,
                endsAt,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
