package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a template tier and its current status. */
public final class TemplateTier {
    private String code;
    private String label;
    private final List<String> tags;
    private String title;
    private final double score;
    private final boolean archived;
    private final double budget;
    private final boolean visible;
    private TemplateTierStatus status;

    public TemplateTier(
            String code,
            String label,
            List<String> tags,
            String title,
            double score,
            boolean archived,
            double budget,
            boolean visible,
            TemplateTierStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.title = title;
        this.score = score;
        this.archived = archived;
        this.budget = budget;
        this.visible = visible;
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

    public List<String> getTags() {
        return tags;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isVisible() {
        return visible;
    }

    public TemplateTierStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TemplateTierStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "template tier", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round((score - budget) * 100.0) / 100.0;
    }

    public TemplateTier copy() {
        return new TemplateTier(code, label, tags, title, score, archived, budget, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
