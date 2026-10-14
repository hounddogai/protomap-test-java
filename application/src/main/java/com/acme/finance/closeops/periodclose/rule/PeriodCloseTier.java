package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One period close tier, with what the planners need to act on it. */
public final class PeriodCloseTier {
    private String code;
    private String title;
    private final List<String> tags;
    private String notes;
    private final String glAccount;
    private final String unit;
    private int endsAt;
    private PeriodCloseTierStatus status;

    public PeriodCloseTier(
            String code,
            String title,
            List<String> tags,
            String notes,
            String glAccount,
            String unit,
            int endsAt,
            PeriodCloseTierStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.notes = notes;
        this.glAccount = glAccount;
        this.unit = unit;
        this.endsAt = endsAt;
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

    public List<String> getTags() {
        return tags;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getUnit() {
        return unit;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public PeriodCloseTierStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseTierStatus status) {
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

    public boolean canMoveTo(PeriodCloseTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PeriodCloseTierStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PeriodCloseTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public PeriodCloseTier copy() {
        return new PeriodCloseTier(code, title, tags, notes, glAccount, unit, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
