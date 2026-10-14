package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.text.Text;

/** A nav allocation as the nav team keeps it. */
public final class NavAllocation {
    private String code;
    private String label;
    private String notes;
    private String category;
    private final String country;
    private final String title;
    private final boolean pinned;
    private final double score;
    private NavAllocationStatus status;

    public NavAllocation(
            String code,
            String label,
            String notes,
            String category,
            String country,
            String title,
            boolean pinned,
            double score,
            NavAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.category = category;
        this.country = country;
        this.title = title;
        this.pinned = pinned;
        this.score = score;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCountry() {
        return country;
    }

    public String getTitle() {
        return title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getScore() {
        return score;
    }

    public NavAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(NavAllocationStatus status) {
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

    public boolean canMoveTo(NavAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == NavAllocationStatus.SCHEDULED || next == NavAllocationStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == NavAllocationStatus.COMPLETED || next == NavAllocationStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == NavAllocationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NavAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return score;
    }

    public NavAllocation copy() {
        return new NavAllocation(code, label, notes, category, country, title, pinned, score, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
