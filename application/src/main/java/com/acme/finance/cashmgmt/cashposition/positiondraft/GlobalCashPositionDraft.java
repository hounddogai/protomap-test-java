package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.text.Text;

/** A global cash position draft. Its code is unique within a tenant. */
public final class GlobalCashPositionDraft {
    private final String code;
    private String label;
    private String description;
    private int startsAt;
    private String glAccount;
    private final String segment;
    private final double ratio;
    private final String entityCode;
    private final int limit;
    private final boolean pinned;
    private final String category;
    private GlobalCashPositionDraftStatus status;

    public GlobalCashPositionDraft(
            String code,
            String label,
            String description,
            int startsAt,
            String glAccount,
            String segment,
            double ratio,
            String entityCode,
            int limit,
            boolean pinned,
            String category,
            GlobalCashPositionDraftStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.startsAt = startsAt;
        this.glAccount = glAccount;
        this.segment = segment;
        this.ratio = ratio;
        this.entityCode = entityCode;
        this.limit = limit;
        this.pinned = pinned;
        this.category = category;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getSegment() {
        return segment;
    }

    public double getRatio() {
        return ratio;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCategory() {
        return category;
    }

    public GlobalCashPositionDraftStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCashPositionDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalCashPositionDraftStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalCashPositionDraftStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalCashPositionDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global cash position draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) startsAt * ratio * 100.0) / 100.0;
    }

    public GlobalCashPositionDraft copy() {
        return new GlobalCashPositionDraft(
                code,
                label,
                description,
                startsAt,
                glAccount,
                segment,
                ratio,
                entityCode,
                limit,
                pinned,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
