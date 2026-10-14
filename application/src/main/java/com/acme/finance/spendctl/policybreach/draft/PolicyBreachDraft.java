package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;

/** A policy breach draft as the policy breach team keeps it. */
public final class PolicyBreachDraft {
    private String code;
    private String name;
    private final String unit;
    private String title;
    private final String label;
    private int revision;
    private final int windowDays;
    private final double discount;
    private final double fxRate;
    private final String ownerId;
    private final double budget;
    private PolicyBreachDraftStatus status;

    public PolicyBreachDraft(
            String code,
            String name,
            String unit,
            String title,
            String label,
            int revision,
            int windowDays,
            double discount,
            double fxRate,
            String ownerId,
            double budget,
            PolicyBreachDraftStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.title = title;
        this.label = label;
        this.revision = revision;
        this.windowDays = windowDays;
        this.discount = discount;
        this.fxRate = fxRate;
        this.ownerId = ownerId;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getBudget() {
        return budget;
    }

    public PolicyBreachDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PolicyBreachDraftStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double netVolume() {
        return Math.round(((double) revision - fxRate) * 100.0) / 100.0;
    }

    public PolicyBreachDraft copy() {
        return new PolicyBreachDraft(
                code,
                name,
                unit,
                title,
                label,
                revision,
                windowDays,
                discount,
                fxRate,
                ownerId,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
