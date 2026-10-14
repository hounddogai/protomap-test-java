package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a journal assignment and its current status. */
public final class JournalAssignment {
    private String code;
    private String title;
    private double discount;
    private final boolean visible;
    private String name;
    private final List<String> tags;
    private int endsAt;
    private double budget;
    private double fxRate;
    private JournalAssignmentStatus status;

    public JournalAssignment(
            String code,
            String title,
            double discount,
            boolean visible,
            String name,
            List<String> tags,
            int endsAt,
            double budget,
            double fxRate,
            JournalAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.visible = visible;
        this.name = name;
        this.tags = tags;
        this.endsAt = endsAt;
        this.budget = budget;
        this.fxRate = fxRate;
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

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public JournalAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(JournalAssignmentStatus status) {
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

    public boolean canMoveTo(JournalAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == JournalAssignmentStatus.PUBLISHED || next == JournalAssignmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == JournalAssignmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(JournalAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "journal assignment", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round(((double) endsAt - budget) * 100.0) / 100.0;
    }

    public JournalAssignment copy() {
        return new JournalAssignment(code, title, discount, visible, name, tags, endsAt, budget, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
